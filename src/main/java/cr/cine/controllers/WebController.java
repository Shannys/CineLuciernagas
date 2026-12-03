package cr.cine.controllers;
import cr.cine.domain.*; 
import cr.cine.repository.*; 
import cr.cine.service.*; 
import java.time.*; 
import java.security.Principal; 
import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.core.Authentication;
@Controller 
public class WebController { private final CineService servicio;
private final ReservaRepository reservas; 
public WebController(CineService s,ReservaRepository r){servicio=s;reservas=r;}
@GetMapping("/") String inicio(){
       return "inicio";} 
@GetMapping("/login") String login(){
    return "login";}
@GetMapping("/destino") String destino(Authentication a)
{return a.getAuthorities().stream().anyMatch(x->x.getAuthority().equals("ROLE_ADMIN"))?"redirect:/admin":"redirect:/cartelera";}
@GetMapping("/cartelera") String cartelera
        (@RequestParam(defaultValue="") String desde,@RequestParam(defaultValue="")
                String hasta,@RequestParam(defaultValue="") 
                String genero,@RequestParam(defaultValue="") 
                        String titulo,Model m){m.addAttribute("funciones",servicio.cartelera(desde.isBlank()?
                                null:LocalDate.parse(desde).atStartOfDay(),hasta.isBlank()?
                                        null:LocalDate.parse(hasta).atTime(23,59,59),genero,titulo));
                                    return "cartelera";}
@GetMapping("/contacto") String contacto(){
        return "contacto";} @PostMapping("/contacto") 
                
        String contacto(@RequestParam String nombre,@RequestParam String email,@RequestParam 
                String mensaje,Model m){m.addAttribute("aviso",nombre.isBlank()||!email.contains("@")||mensaje.isBlank()?"Complete los datos correctamente":"Gracias por contactarnos");return "contacto";}
@GetMapping("/registro") String registro(){
        return "registro";} @PostMapping("/registro") 
        String registro(@RequestParam String nombre,
                @RequestParam String email,@RequestParam 
                        String password,RedirectAttributes a){
            try{var u=new Usuario();u.setNombre(nombre);u.setEmail(email);u.setPassword(password);servicio.guardarUsuario(u,"USUARIO",true);
                return "redirect:/login";}
            catch(Exception e){a.addFlashAttribute("aviso",e.getMessage());
                    return "redirect:/registro";}}
@GetMapping("/reservas") 
        String mis(Principal p,Model m){m.addAttribute("reservas",reservas.findByUsuarioEmailOrderByFechaCreacionDesc(p.getName()));
            return "reservas";}
@GetMapping("/reservas/{id}") 
        String detalle(@PathVariable Long id,Principal p,Model m)
        {m.addAttribute("reservas",java.util.List.of(reservas.findByIdAndUsuarioEmail(id,p.getName()).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND))));
        return "reservas";}
@PostMapping("/reservas/crear") 
        String crear(@RequestParam Long id,@RequestParam 
        int cantidad,Principal p,RedirectAttributes a){
            try{servicio.reservar(id,cantidad,p.getName());a.addFlashAttribute("aviso","Reserva confirmada");}
            catch(Exception e){a.addFlashAttribute("aviso","No fue posible reservar: "+e.getMessage());}
                return "redirect:/reservas";}
@PostMapping("/reservas/{id}/cancelar") String cancelar(@PathVariable Long id,Principal p,RedirectAttributes a){
    try{servicio.cancelar(id,p.getName());a.addFlashAttribute("aviso","Reserva cancelada");}
    catch(Exception e){a.addFlashAttribute("aviso","No fue posible cancelar");}
        return "redirect:/reservas";}}
