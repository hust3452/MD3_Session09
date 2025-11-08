package ra.demo.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.demo.Model.Seed;
import ra.demo.Service.SeedService;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/seedController")
public class SeedController {
    @Autowired
    private SeedService seedService;

    private static final int SIZE=5;
    public List<Integer> getPages(String searchName){
        Long totalItems = seedService.countAllSeeds(searchName);
        int totalPages = (int) Math.ceil((double) seedService.findAllSeed().size() / (float) SIZE);
        List<Integer> listPages = new ArrayList<>();
        for (int i = 1; i <= totalPages; i++) {
            listPages.add(i);
        }
        return listPages;
    }

    @GetMapping("/findAllSeed")
    public String findAllSeed(Model model,
                              @RequestParam(defaultValue = "1") int page,
                              @RequestParam(required = false) String searchName) {
        List<Seed> seeds = seedService.findByPage(page,SIZE,searchName);
        model.addAttribute("seeds", seeds);
        model.addAttribute("listPages", getPages(searchName));
        model.addAttribute("searchName", searchName);
        return "Seed";
    }

    @GetMapping("/initCreateSeed")
    public String initCreateSeed(Model model) {
        Seed seed = new Seed();
        model.addAttribute("seed", seed);
        return "addSeed";
    }

    @PostMapping("/createSeed")
    public String createSeed(@ModelAttribute("seed") Seed seed, Model model) {
    boolean result = seedService.create(seed);
    if (result) {
        return "redirect:findAllSeed";

    }else {
        return "error";
    }
    }

    @GetMapping("/seed/edit/{id}")
    public String showSeed(@PathVariable int id, Model model) {
        model.addAttribute("seed", seedService.findById(id));
//        model.addAttribute("seedId",id);
        return "editSeed";
    }

    @PostMapping("/seed/edit/{id}")
    public String editSeed(@PathVariable int id,@ModelAttribute("seed") Seed seed, Model model) {
        seed.setSeedId(id);
        boolean result = seedService.update(seed);
        if (result) {
            return "redirect:/seedController/findAllSeed";
        }else {
            return "error";
        }
    }

    @GetMapping("/seed/delete/{id}")
    public String deleteSeed(@PathVariable int id) {
        boolean result = seedService.delete(id);
        if (result) {
            return "redirect:/seedController/findAllSeed";
        }else {
            return "error";
        }
    }
}
