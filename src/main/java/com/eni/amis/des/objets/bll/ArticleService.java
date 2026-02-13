package com.eni.amis.des.objets.bll;

import com.eni.amis.des.objets.bo.Article;

import java.util.List;

public interface ArticleService {

    void create(Article article, String creatorPseudo);
    Article findById(int id);
    List<Article> findAll();
    List<Article> findAllActives();

}
