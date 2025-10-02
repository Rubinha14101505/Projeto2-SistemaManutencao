package br.com.aweb.sistema_manutencao.controller;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;

import br.com.aweb.sistema_manutencao.model.SistemaManutencao;
import br.com.aweb.sistema_manutencao.model.StatusManutencao;
import br.com.aweb.sistema_manutencao.repository.SistemaManutencaoRepository;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/sistema")
public class SistemaManutencaoController {

    @Autowired
    SistemaManutencaoRepository sistemaRepository;

    @GetMapping
    public ModelAndView list() {
        return new ModelAndView("sistema/list", Map.of("sistemas",
                sistemaRepository.findAll(Sort.by("dataSolicitacao").descending())));
    }

    @GetMapping("/create")
    public ModelAndView create() {
        return new ModelAndView("sistema/form", Map.of("sistema", new SistemaManutencao()));
    }

    @PostMapping("/create")
    public String create(@Valid SistemaManutencao sistema, BindingResult result) {
        if (result.hasErrors()) {
            return "sistema/form";
        }
        sistemaRepository.save(sistema);
        return "redirect:/sistema";
    }

    @GetMapping("/edit/{id}")
    public ModelAndView edit(@PathVariable Long id) {
        Optional<SistemaManutencao> sistema = sistemaRepository.findById(id);
        if (sistema.isPresent() && sistema.get().getStatus() != StatusManutencao.FINALIZADA) {
            return new ModelAndView("sistema/form", Map.of("sistema", sistema.get()));
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/edit/{id}")
    public String edit(@Valid SistemaManutencao sistema, BindingResult result) {
        if (result.hasErrors()) {
            return "sistema/form";
        }
        sistemaRepository.save(sistema);
        return "redirect:/sistema";
    }

    @GetMapping("/delete/{id}")
    public ModelAndView delete(@PathVariable Long id) {
        Optional<SistemaManutencao> sistema = sistemaRepository.findById(id);
        if (sistema.isPresent()) {
            return new ModelAndView("sistema/delete", Map.of("sistema", sistema.get()));
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/delete/{id}")
    public String delete(SistemaManutencao sistema) {
        sistemaRepository.delete(sistema);
        return "redirect:/sistema";
    }

    @PostMapping("/finalizar/{id}")
public String finalizar(@PathVariable Long id) {
    try {
        Optional<SistemaManutencao> optionalSistema = sistemaRepository.findById(id);
        
        if (optionalSistema.isPresent() && optionalSistema.get().getDataEncerramento() == null) {
            SistemaManutencao sistema = optionalSistema.get();
            sistema.setDataEncerramento(LocalDateTime.now());
            sistema.setStatus(StatusManutencao.FINALIZADA);
            sistemaRepository.save(sistema);
        }
        
        return "redirect:/sistema";
        
    } catch (Exception e) {
        return "redirect:/sistema";
    }
}



    @PostMapping("/iniciar/{id}")
public String iniciar(@PathVariable Long id) {
    System.out.println("=== INICIANDO MANUTENÇÃO ===");
    
    sistemaRepository.findById(id).ifPresent(sistema -> {
        System.out.println("Solicitante: " + sistema.getNomeSolicitante());
        System.out.println("Status atual: " + sistema.getStatus());
        
        // Muda para EM_ANDAMENTO
        sistema.setStatus(StatusManutencao.EM_ANDAMENTO);
        sistemaRepository.save(sistema);
        
        System.out.println("Novo status: " + sistema.getStatus());
        System.out.println("=== MANUTENÇÃO INICIADA ===");
    });
    
    return "redirect:/sistema";
}
}
