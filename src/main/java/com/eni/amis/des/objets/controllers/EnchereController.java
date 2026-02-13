package com.eni.amis.des.objets.controllers;

import com.eni.amis.des.objets.bll.ArticleService;
import com.eni.amis.des.objets.bo.Article;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class EnchereController {

  private final ArticleService articleService;

  public EnchereController(ArticleService articleService) {
      this.articleService = articleService;
  }

  @GetMapping("/DetailVente/{id}")
  public String afficherDetailVente(@PathVariable("id") int id, Model model) {
      // Récupérer les détails de l'article via le service
      Article article = articleService.findById(id);

      // Ajouter les détails au modèle pour la vue
      model.addAttribute("article", article);

      // Retourner la vue "DetailVente"
      return "DetailVente";
  }
}
