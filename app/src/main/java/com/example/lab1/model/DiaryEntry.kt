package com.example.lab1.model

class DiaryEntry(override val id: Int, override val title: String, var content: String, var date: String, var emotion: Emotion = Emotion.CALM, var photoPath: String? = null) : BaseEntry(id, title){
    constructor(id: Int, title: String, content: String, emotion: Emotion):
            this(id, title, content, "Unknown date", emotion)

    constructor(id: Int, title: String, content: String, photoPath: String?) :
            this(id, title, content, "Unknown date", Emotion.CALM, photoPath)

    override fun displayInfo() {
        super.displayInfo()
        println("Content: $content")
        println("Date: $date")
    }

    fun printSummary(){
        println("Title: $title")
        println("Emotion: $emotion")
    }

    fun getShortContent(): String{
        return if(content.length > 20){
            content.substring(0, 20) + "..."
        } else {
            content
        }
    }

    fun showPhotoInfo() {
        println(photoPath?.length)
    }

    companion object{
        fun generateId(): Int {
            return (1000..9999).random()
        }
    }
}