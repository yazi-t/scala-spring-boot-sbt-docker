package com.base.crud.app.controller

import com.base.crud.app.model.Article
import com.base.crud.app.service.ArticleService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.{ModelAttribute, PathVariable, RequestMapping, RequestMethod}

import scala.jdk.CollectionConverters.*

@Controller
class ArticleController @Autowired (articleService: ArticleService) {

  @RequestMapping(Array("/article"))
  def articles(model: Model): String = {
    model.addAttribute("articles", articleService.getAllArticles.asJava)
    "articles"
  }

  @RequestMapping(path = Array("/article/create"), method = Array(RequestMethod.GET))
  def createArticle: String = {
    "create-article"
  }

  @RequestMapping(path = Array("article/save"), method = Array(RequestMethod.POST))
  def saveArticle(@ModelAttribute("article") article: Article): String = {
    articleService.saveArticle(article)
    "redirect:/article"
  }

  @RequestMapping(path = Array("article/edit/{id}"))
  def editArticle(@PathVariable("id") id: Long, model: Model): String = {
    model.addAttribute("article", articleService.getArticleById(id).get)
    "update-article"
  }

  @RequestMapping(path = Array("article/delete/{id}"))
  def deleteArticle(@PathVariable("id") id: Long): String = {
    articleService.deleteArticle(id)
    "redirect:/article"
  }
}
