package com.assad.myapplication.domain
import javax.inject.Inject

class GetAnyJokeUseCase @Inject constructor(
    private val repository: JokeRepository // Hilt injects the repository here
) {
    // 'operator' lets us call the class instance like a function
    // 'suspend' is needed because it's doing network I/O
    suspend operator fun invoke(): String {
        return try {
            val response = repository.getJoke()
            if (response.error) {
                "Error: Could not fetch joke."
            } else {
                when (response.type) {
                    "single" -> response.joke ?: "An empty joke... how strange."
                    "twopart" -> "${response.setup}\n\n${response.delivery}"
                    else -> "Unknown joke format."
                }
            }
        } catch (e: Exception) {
            "Error: ${e.message}"
        }
    }
}
