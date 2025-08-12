package com.bigminds.recyclerview

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    var retrofit = Retrofit.Builder()
        .baseUrl("https://jsonplaceholder.typicode.com")
        .addConverterFactory(GsonConverterFactory.create()) //library responsible for changing data  between json and kotlin objects
        .build()

    //Generic function - allows to invoke arguments of any type in any order
    //Useful when you want to accept different data types and return
    //we use generic type if we want to preserve the data type of a variable unlike "Any"( super type)
    fun <T> buildApiClient(apiInterface: Class<T>):T{
        return retrofit.create(apiInterface)
    }
}