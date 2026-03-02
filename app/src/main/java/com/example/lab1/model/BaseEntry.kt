package com.example.lab1.model

open class BaseEntry(open val id: Int, open val title: String) {
    open fun displayInfo(){
        println("ID: $id")
        println("Title: $title")
    }
}