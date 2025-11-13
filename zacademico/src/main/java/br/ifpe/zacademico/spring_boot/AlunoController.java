package br.ifpe.zacademico.spring_boot;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import br.ifpe.zacademico.model.DAO.AlunoDAO;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class AlunoController {
    private final AlunoDAO alunoDAO;

    public AlunoController(AlunoDAO alunoDAO) {
        this.alunoDAO = alunoDAO;
    }

    @GetMapping("/aluno")
    public String formularioCadastro(Model model) {
        
        model.addAttribute("aluno",new Aluno());
        
        return "aluno";
    }
    
}
    

