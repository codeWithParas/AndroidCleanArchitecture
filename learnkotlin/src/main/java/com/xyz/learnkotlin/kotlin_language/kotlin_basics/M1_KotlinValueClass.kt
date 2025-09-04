package com.xyz.learnkotlin.kotlin_language.kotlin_basics

class M1_KotlinValueClass {
}

// Wrapper Classes :  https://www.youtube.com/watch?v=XKEBjp1k8cQ

// A value class in Kotlin is a special kind of class that is primarily used to wrap a single value.
// The key idea is to create a new type that is distinct from the underlying type it wraps, but without incurring the performance penalty of creating a full-fledged object at runtime.

// Why we need wrapper ? int (primitive : c language) -> Integer (Wrapper of int : java class)
// Answer : Wrapper used to provide type safety for any framework(collection) object.
// Example : ArrayList list = new ArrayList(); -> ArrayList<Integer> list = new ArrayList<Integer>();
// Pros : Code becomes more precise.
// Cons : Introduces runtime overhead due to additional heap allocations.

// Value Class :  https://www.youtube.com/watch?v=KbNM7WK-Rl8


@JvmInline
value class UserId(val id: Int)
@JvmInline
value class Email(val address: String)

fun findUser(userId: UserId): User? {
    // ... implementation ...
    return null
}

fun sendEmail(email: Email, message: String) {
    // ... implementation ...
}

fun main() {
    val userId = UserId(123)
    val email = Email("test@example.com")

    val user = findUser(userId) // Correct: passing a UserId
    // val user = findUser(123) // Error: type mismatch

    sendEmail(email, "Hello!") // Correct: passing an Email
    // sendEmail("test@example.com", "Hello!") // Error: type mismatch
}

// Value class v/s Data Class
/*Key Features: Value class - ValueClass shows InlineClass behaviour.
This doesn't conceptually represent any object related concept. It jus used for type safety.
- Type Safety: Create new types that are distinct from the underlying type.
- No Runtime Overhead: The compiler tries to avoid creating a wrapper object at runtime.
- Single Property: Must have exactly one property in the primary constructor.
- Value-Based: value classes are value-based. They don't have an identity.
- No identity: Value classes don't have an identity.
- No inheritance: Value classes cannot inherit from classes or interfaces.
- No constructors: Value classes do not have constructors.
- No automatic method generation: Value classes do not have automatic method generation.*/


/*
Key Features: Data Class
Based on object orientation concept.
- Automatic Method Generation: The compiler automatically generates the following methods:
    equals(): For structural equality checks (comparing the content of the objects).
    hashCode(): For use in hash-based collections (like HashMap).
    toString(): For a human-readable string representation of the object.
    componentN(): For destructuring declarations (e.g., val (name, age) = person).
    copy(): For creating a new object with some properties modified.
-Multiple Properties: Can have multiple properties in the primary constructor.
-Mutability: Properties can be val (read-only) or var (mutable).
-Reference Type: data classes are reference types. This means that variables of a data class type hold references to objects in memory.
-Identity: Data classes have an identity.
-Inheritance: Data classes can inherit from classes and interfaces.
-Constructors: Data classes can have constructors.*/
