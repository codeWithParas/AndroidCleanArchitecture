package com.xyz.learnkotlin.kotlin_language.kotlin_collection

import kotlin.streams.toList

class TestKotlinList {

}

fun main() {
    println(isIsomorphic("egg", "add"))   // true
    println(isIsomorphic("foo", "bar"))   // false
    println(isIsomorphic("paper", "title")) // true
    println(isIsomorphic("bbbaaaba", "aaabbbba")) // false
    println(isIsomorphic("baba", "abba")) // false
    println(isIsomorphic("bada", "baba")) // false
}

fun isIsomorphic(s: String, t: String): Boolean {

    val map1 = mutableMapOf<Char, Char>()
    //val map2 = mutableMapOf<Char, Char>()

    for (i in s.indices){
        val c1 = s[i]
        val c2 = t[i]

        // check if key already present
        if(map1.contains(c1)) {
            if(map1[c1] != c2){
                return false
            }
        } else {
            // check if value already presented
            if(map1.filter { it.value == c2 }.isNotEmpty()){
                return false
            } else {
                map1[c1] = c2
            }

        }
    }

    return true;
}