package br.edu.ifpb.home;

import br.edu.ifpb.product.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String home(Model model) {
        List<Product> products = List.of(
//                new Product("TV", 2500.0),
                new Product("Notebook", 2500.0)
        );
        model.addAttribute("products", products);
        return "index";
    }
}
