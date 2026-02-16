package hu.obuda.devops.fibonaccirestapi.service

import org.springframework.stereotype.Service

@Service
class FibonacciService {
    fun fibonacci(n: Int): Int {
        return when {
        n <= 0 -> 0 // Handle invalid input
        n == 1 -> 1 // First element
        n == 2 -> 1 // Second element
        else -> fibonacci(n - 1) + fibonacci(n - 2)
        }
    }
}