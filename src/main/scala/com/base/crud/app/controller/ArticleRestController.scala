package com.base.crud.app.controller

import com.base.crud.app.model.Article
import com.base.crud.app.service.ArticleService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.{GetMapping, PathVariable, PostMapping, RequestBody, RequestMapping, RestController}

import scala.jdk.CollectionConverters._
import java.util

@RestController
@RequestMapping(Array("/api/article"))
class ArticleRestController @Autowired (val articleService: ArticleService) {

  @PostMapping(Array("create"))
  def createArticle(@RequestBody article: Article): Article = {
    articleService.saveArticle(article)
  }

  @GetMapping(Array("get-all"))
  def getAll: util.List[Article] = {
    articleService.getAllArticles.asJava
  }

  @GetMapping(Array("get/{id}"))
  def get(@PathVariable id: Long): Article = {
    articleService.getArticleById(id).orNull
  }
}
