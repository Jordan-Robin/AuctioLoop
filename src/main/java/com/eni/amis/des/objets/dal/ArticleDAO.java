package com.eni.amis.des.objets.dal;

import com.eni.amis.des.objets.bo.Article;
import java.util.List;

public interface ArticleDAO {

    List<Article> getEncheresActives();
    Article findById(int id);
	void create(Article article);
	List<Article> findAll();
}

