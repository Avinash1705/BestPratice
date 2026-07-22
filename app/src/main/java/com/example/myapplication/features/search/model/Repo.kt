package com.example.myapplication.features.search.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Repo(
    val description: String?,
    @SerialName("forks_count")
    val forksCount: Int,
    @SerialName("html_url")
    val url: String,
    val id: Int,
    val name: String,
    val owner: Owner,
    @SerialName("stargazers_count")
    val stargazersCount: Int
)