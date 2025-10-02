package com.example.myapplication

fun main(){

    val p1 = Person("GIORGI",1)
    p1.name = "nika"


    val s1 = Student("saba",2,20,3.45)



}
 open class  Person(var name:String, val id:Int){
//    val name = ""
//    val id = 0

     open fun study(a:Int, b:Double):Boolean{
        return false
    }


}
 class Student(name: String, id: Int, val age:Int, val gpa:Double):Person(name, id){
//    val age = 0

    }

}