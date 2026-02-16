Simple Todo app scaffold (Kotlin, Room, Retrofit stub, MVVM).

How to use:
- Import this folder as an Android Studio project (create standard root Gradle files if needed).
- Add Android Gradle plugin and Kotlin plugin in root build files.
- In `app/build.gradle` include dependencies: Room, Retrofit, Lifecycle, RecyclerView, Material.
- Replace `RetrofitClient.BASE_URL` with your real API endpoint.

Notes:
- This is a minimal, easy-to-read implementation focused on Room + MVVM + Retrofit sync.
- For production add error handling, authentication, and background sync workmanager.
