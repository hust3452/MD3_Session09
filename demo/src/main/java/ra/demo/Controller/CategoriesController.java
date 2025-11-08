package ra.demo.Controller;

import jdk.jfr.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.demo.Model.Categories;
import ra.demo.Service.Service;

import java.util.List;

@Controller
@RequestMapping("/categoriesController")
public class CategoriesController {
    @Autowired
    private Service service;

    @GetMapping("/findAll")
    public String findAll(Model model) {
        List<Categories> categories = service.findAll();
        model.addAttribute("categories", categories);
        return "Category";
    }

    @GetMapping("initCreate")
    public String initCreate(Model model) {
        Categories catalog =new Categories();
        model.addAttribute("catalog", catalog);
        return "addCategory";
    }

    @PostMapping("create")
    public String create(Categories catalog) {
        boolean result = service.create(catalog);
        if (result) {
            return "redirect:findAll";
        }else {
            return "error";
        }
    }

}
