package com.ceva.kotlin.ch02.uno

fun main(){
    print("What was your experience with us? (please rate us from 1 to 5): ")
    val rate = readln()

    print("Please leave a message: ")
    val message = readln()

    println("Thank you for your opinion \nYou left us a rating of $rate \nThe text of your comment: $message")
}