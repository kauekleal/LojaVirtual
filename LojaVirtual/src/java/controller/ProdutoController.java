package controller;

import dao.ProdutoDAO;
import model.Produto;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProdutoController {

    private ProdutoDAO dao = new ProdutoDAO();

    @GetMapping("/index.htm")
    public String indexAlt() {
    return "index";
}

    @RequestMapping(value = "/buscar", method = RequestMethod.POST)
    public String buscarProduto(@RequestParam("id") int id, Model model) {

        Produto produto = dao.buscarPorId(id);

        if (produto != null) {
            model.addAttribute("produto", produto);
        } else {
            model.addAttribute("mensagem", "Produto não encontrado");
        }

        return "resultado";
    }
}