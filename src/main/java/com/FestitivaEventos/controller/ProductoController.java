/*
 * package com.senasoft.ecomerce.controller;
 * 
 * import java.util.Optional;
 * 
 * import org.slf4j.Logger; import org.slf4j.LoggerFactory; import
 * org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.stereotype.Controller; import
 * org.springframework.ui.Model; import
 * org.springframework.web.bind.annotation.GetMapping; import
 * org.springframework.web.bind.annotation.PathVariable; import
 * org.springframework.web.bind.annotation.PostMapping; import
 * org.springframework.web.bind.annotation.RequestMapping;
 * 
 * import com.senasoft.ecomerce.model.Producto; import
 * com.senasoft.ecomerce.model.Usuario; import
 * com.senasoft.ecomerce.service.IProductoService; import
 * com.senasoft.ecomerce.service.IUsuarioService;
 * 
 * import jakarta.servlet.http.HttpSession;
 * 
 * @Controller
 * 
 * @RequestMapping("/productos") public class ProductoController {
 * 
 * // instacia de logger private final Logger LOGGER = (Logger)
 * LoggerFactory.getLogger(ProductoController.class);
 * 
 * @Autowired private IProductoService ps;
 * 
 * @Autowired private IUsuarioService us;
 * 
 * @GetMapping("") public String show(Model model) {
 * model.addAttribute("productos", ps.findAll()); return "productos/show"; }
 * 
 * @GetMapping("/create") public String create() { return "productos/create"; }
 * 
 * @PostMapping("/save") public String save(Producto producto, HttpSession
 * session) { LOGGER.warn("Producto a guaradar:{}", producto); Usuario u =
 * us.findById(Integer.parseInt(session.getAttribute("idUsuario").toString())).
 * get(); producto.setUsuario(u); ps.save(producto); return
 * "redirect:/productos"; }
 * 
 * @GetMapping("/edit/{id}") public String edit(Model model, @PathVariable
 * Integer id) { Producto p = new Producto(); Optional<Producto> op =
 * ps.get(id); p = op.get(); LOGGER.warn("Produto por id:{}", p);
 * model.addAttribute("producto", p); return "productos/edit"; }
 * 
 * @PostMapping("/update") public String update(Producto producto) {
 * LOGGER.warn("Produto a actualizar:{}", producto); Producto p = new
 * Producto(); p = ps.get(producto.getIdProductos()).get();
 * producto.setUsuario(p.getUsuario()); ps.update(producto); return
 * "redirect:/productos"; }
 * 
 * @GetMapping("/delete/{id}") public String delete(@PathVariable Integer id) {
 * ps.delete(id); return "redirect:/productos"; } }
 */