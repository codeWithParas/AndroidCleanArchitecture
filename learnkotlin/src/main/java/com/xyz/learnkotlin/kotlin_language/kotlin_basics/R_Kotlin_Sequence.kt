package com.xyz.learnkotlin.kotlin_language.kotlin_basics

// kotlin Sequence ? -- Gemini

// ** I think name "Sequence" is given on the basis of functionality behaviour that how it executes.
// we would use a Sequence<Int> type for synchronously compute values w.r.t each step of computation.

// --------------- Summary from previous conclusion -------------
// Example : Here we have a list of numbers
// Doing operation using Normal(Eager) Approach :- numbers -> filter -> map -> take -> toList()
//          After each "->" step a new list will be created.
// But when we convert data to Sequence :- numbers.asSequence() -> filter -> map -> take -> toList()
// So every step "->" execution will be done here for each index item and item then added into a list in the last.
// After performing for each index, a final list will be created and returned.


// ----------------------- PREVIOUS DISCUSSION ------------------------

// No Warehouse Concept (No Eager Approach) i.e factory only produces a widget when you specially ask for it.

// Let's dive into Kotlin Sequence! It's a powerful tool for working with collections in a
// lazy and efficient way, especially when dealing with multiple operations.

// What is a Kotlin Sequence ?
// In essence, a Sequence in Kotlin is a collection-like type that represents a potentially
// infinite series of elements. However, unlike regular collections (like List or Set), a Sequence
// doesn't actually hold the elements in memory. Instead, it defines how to produce those elements
// when they are needed.

// Key Characteristics of Sequences
/*
* Lazy Evaluation: This is the core concept. Sequences are evaluated lazily. This means that the elements
*               are computed only when they are explicitly requested, not when the sequence is created.
* Intermediate Operations: Sequences support intermediate operations (like map, filter, take, etc.) that transform
*               the sequence. These operations are also lazy. They don't execute immediately. Instead, they build up a chain of operations that will be applied later.
* Terminal Operations: Terminal operations (like toList, count, first, forEach, etc.) trigger the actual computation
*               of the sequence. When you call a terminal operation, the entire chain of operations is executed, and the results are produced.
* Memory Efficiency: Because sequences don't store elements, they can be very memory-efficient, especially
*               when dealing with large or infinite data sets.
* Potentially Infinite: Sequences can represent potentially infinite series of elements. This is possible because
*               they don't need to store all the elements in memory.
* */

// How Sequences Work: An Analogy
// Imagine a factory that produces custom-made widgets.
/*
* Regular Collection (Eager): The factory has to produce all the widgets upfront and store them in a warehouse.
*   Then, when you ask for a specific widget, they just grab it from the warehouse.
* Sequence (Lazy): The factory only produces a widget when you specifically ask for it. They have a set of
*       instructions (the sequence) that tells them how to make each widget. They don't make any widgets until you place an order.
*/

/*
* Examples : Using Eager Approach (Not Good Approach)
* Let's say you have a list of numbers, and you want to:
* - Filter out the even numbers.
* - Multiply the remaining numbers by 2.
* - Take the first 3 results.
* - Convert the result to a list.
* */

/*fun main() {
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    val result = numbers
        .filter { it % 2 != 0 } // Filter: Creates a new list
        .map { it * 2 }        // Map: Creates another new list
        .take(3)               // Take: Creates yet another new list
        .toList()              // Convert to a list

    println(result) // Output: [2, 6, 10]
}*/

// Lazy Approach (Using Sequences)
fun main() {
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    val result = numbers.asSequence() // Convert to a sequence
        .filter { it % 2 != 0 } // Filter: Adds an operation to the sequence
        .map { it * 2 }        // Map: Adds another operation
        .take(3)               // Take: Adds another operation
        .toList()              // Terminal operation: Triggers the computation

    println(result) // Output: [2, 6, 10]
}

/*
* Eager Approach: In the eager approach, each operation (filter, map, take) creates a new intermediate list. This can be
*       inefficient, especially with large collections.
* Lazy: In the lazy approach, the sequence only remembers the operations. No new lists are created until toList()
*       is called. The operations are applied to each element as it's needed.
* asSequence(): This function converts a collection to a sequence.
* toList(): This function is a terminal operation that triggers the computation of the sequence and returns the
*       result as a list.
* */

//How Lazy Evaluation Works in the Example
//asSequence(): The list is converted to a sequence. No computation happens yet.
//filter { it % 2 != 0 }: The sequence now knows it needs to filter out even numbers. No filtering happens yet.
//map { it * 2 }: The sequence now knows it needs to multiply the remaining numbers by 2. No mapping happens yet.
//take(3): The sequence now knows it only needs the first 3 results. No taking happens yet.
//toList(): This is the terminal operation. Now, the sequence starts to compute:
//
//  It takes the first number (1).
//  It checks if it's odd (it is).
//  It multiplies it by 2 (result: 2).
//  It adds 2 to the result list.
//  It takes the next number (2).
//  It checks if it's odd (it's not).
//  It skips it.
//  It takes the next number (3).
//  It checks if it's odd (it is).
//  It multiplies it by 2 (result: 6).
//  It adds 6 to the result list.
//...and so on, until it has 3 elements in the result list.
//
// Benefits of Sequences
//Efficiency: Avoids creating intermediate collections, saving memory and time.
//Performance: Can be faster than eager evaluation, especially with large collections and multiple operations.
//Infinite Sequences: Can represent potentially infinite data sets.
//Readability: Can make the code more readable.
//
// When to Use Sequences
//Large Collections: When you're working with large collections and performing multiple operations.
//Multiple Operations: When you have a chain of operations (like filter, map, take, etc.).
//Infinite Data: When you're dealing with potentially infinite data streams.
//Performance: When performance is critical.
//
// When Not to Use Sequences
//Small Collections: For very small collections, the overhead of setting up the sequence might outweigh the benefits.
//Simple Operations: If you're only doing one or two simple operations, eager evaluation might be simpler and just as efficient.
//Random access: If you need random access to the elements, sequences are not the best choice.

