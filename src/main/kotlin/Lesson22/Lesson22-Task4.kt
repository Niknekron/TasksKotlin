package org.example.Lesson22

data class MainScreenState(
    val data: String = "",
    val isLoading: Boolean = false,
)

class MainScreenViewModel {
    var mainScreenState: MainScreenState = MainScreenState()
        private set

    fun loadData() {
        mainScreenState = MainScreenState(data = "", isLoading = true)
        println("Step 1 (no data): ${mainScreenState}")

        mainScreenState = mainScreenState.copy(isLoading = true)
        println("Step 2 (loading): ${mainScreenState}")

        Thread.sleep(1000) //Имитация ожидания ответа от сервера

        mainScreenState = mainScreenState.copy(
            data = "Data from server",
            isLoading = false,
        )
        println("Step 3 (data loaded): ${mainScreenState}")
    }
}

fun main() {
    val viewModel = MainScreenViewModel()
    viewModel.loadData()
}