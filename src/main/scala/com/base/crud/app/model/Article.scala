package com.base.crud.app.model

import scala.compiletime.uninitialized
import scala.beans.BeanProperty

import jakarta.persistence.{Column, Entity, GeneratedValue, GenerationType, Id, Table}

@Entity
@Table(name = "article")
class Article {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  @Column(name = "id")
  @BeanProperty
  var id: Long = uninitialized

  @BeanProperty
  @Column(name = "title", length = 256)
  var title: String = uninitialized

  @BeanProperty
  @Column(name = "content", length = 1024)
  var content: String = uninitialized
}
