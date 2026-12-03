package cr.cine.controllers;
import cr.cine.domain.*; 
import cr.cine.repository.*; 
import cr.cine.service.*; 
import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model; 
import org.springframework.web.bind.annotation.*; 
import org.springframework.web.servlet.mvc.support.RedirectAttributes; 
import org.springframework.validation.BindingResult; 
import java.time.*; 
import java.math.*;
@Controller 
@RequestMapping("/admin")
    public class AdminController { 
        private final CineService servicio; 
        
        private final UsuarioRepository usuarios; 
        
        private final PeliculaRepository peliculas; 
        
        private final FuncionRepository funciones; 
    
    public AdminController(CineService s,UsuarioRepository u,PeliculaRepository p,FuncionRepository f)
    {servicio=s;usuarios=u;peliculas=p;funciones=f;} 
    @GetMapping 
        String panel(){
            return "admin";
        }
@GetMapping("/usuarios") 
        String listarUsuario(Model m){m.addAttribute("items",usuarios.findAll());
            return "usuarios";
        }
@GetMapping("/usuarios/nuevo") 
        String nuevoUsuario(Model m){m.addAttribute("item",new Usuario());
        return "usuarios-form";
        }
@GetMapping("/usuarios/{id}") 
        String editarUsuario(@PathVariable Long id,Model m){
            var item=usuarios.findById(id).orElseThrow();m.addAttribute("item",item);  
                return "usuarios-form";
        }
@PostMapping
        ("/usuarios/guardar") 
        String guardarUsuario(
                @RequestParam(required=false) Long id,
                @RequestParam String nombre,
                @RequestParam String email,
                @RequestParam(defaultValue="") String password,
                @RequestParam String rol,
                @RequestParam(defaultValue="false") boolean activo,RedirectAttributes a){
                   try{var u=new Usuario();
                   u.setId(id);
                   u.setNombre(nombre);
                   u.setEmail(email);
                   u.setPassword(password);
                   u.setActivo(activo);
                   servicio.guardarUsuario(u,rol,false);
                   a.addFlashAttribute("aviso","Usuario guardado");
                   
                   }
                   catch(Exception e){
                       a.addFlashAttribute("aviso","No se pudo guardar: "+e.getMessage());
                   
                   }
                   
                   return "redirect:/admin/usuarios";
        }
@PostMapping
        ("/usuarios/{id}/desactivar")   
            String desactivarUsuario(@PathVariable Long id){
                var u=usuarios.findById(id).orElseThrow();  
                u.setActivo(false);
                usuarios.save(u);
                return "redirect:/admin/usuarios";
            }
@GetMapping
        ("/peliculas") 
        String listarPelicula(Model m){m.addAttribute("items",peliculas.findAll());
            return "peliculas";
        }
@GetMapping
        ("/peliculas/nuevo") 
        String nuevoPelicula(Model m){m.addAttribute("item",new Pelicula());
            return "peliculas-form";
        }
@GetMapping
        ("/peliculas/{id}")
         String editarPelicula(@PathVariable Long id,Model m){
             var item=peliculas.findById(id).orElseThrow();m.addAttribute("item",item);
             return "peliculas-form";
         }
@PostMapping
        ("/peliculas/guardar") 
        String guardarPelicula(@ModelAttribute Pelicula item,BindingResult errores,RedirectAttributes a){
            try{if(errores.hasErrors())
                throw new IllegalArgumentException("Revise los datos");
            servicio.guardarPelicula(item);a.addFlashAttribute("aviso","Película guardada");
            }
            catch(Exception e){a.addFlashAttribute("aviso","No se pudo guardar: "+e.getMessage());
            }
            return "redirect:/admin/peliculas";
        }
@PostMapping
        ("/peliculas/{id}/desactivar")
         String desactivarPelicula(@PathVariable Long id){
             var p=peliculas.findById(id).orElseThrow();
             p.setActiva(false);
             servicio.guardarPelicula(p);
                
             return "redirect:/admin/peliculas";
         }
@GetMapping
        ("/funciones") 
        String listarFuncion(Model m){m.addAttribute("items",funciones.findAll());
        return "funciones";
        }
@GetMapping
        ("/funciones/nuevo") 
        String nuevoFuncion(Model m){m.addAttribute("item",new Funcion());
        m.addAttribute("peliculas",peliculas.findAll());
        return "funciones-form";
        }
@GetMapping
        ("/funciones/{id}") 
        String editarFuncion(@PathVariable Long id,Model m){
            var item=funciones.findById(id).orElseThrow();
            m.addAttribute("item",item);
            m.addAttribute("peliculas",peliculas.findAll());
            return "funciones-form";
        }
@PostMapping
        ("/funciones/guardar") 
        String guardarFuncion(
                @ModelAttribute Funcion item,BindingResult errores,@RequestParam Long peliculaId,RedirectAttributes a){
            try{if(errores.hasErrors())
                throw new IllegalArgumentException("Revise los datos");
            item.setPelicula(peliculas.findById(peliculaId).orElseThrow());
            servicio.guardarFuncion(item);
            a.addFlashAttribute("aviso","Función guardada");
            }
            catch(Exception e){a.addFlashAttribute("aviso","No se pudo guardar: "+e.getMessage());
            }
            return "redirect:/admin/funciones";
        }
@PostMapping
        ("/funciones/{id}/desactivar")
         String desactivarFuncion(@PathVariable Long id){
             var f=funciones.findById(id).orElseThrow();
             f.setActiva(false);
             servicio.guardarFuncion(f);
                return "redirect:/admin/funciones";
         }
}