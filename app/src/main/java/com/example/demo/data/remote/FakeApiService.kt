package com.example.demo.data.remote

import com.example.demo.data.model.Article
import kotlinx.coroutines.delay

class FakeApiService : ApiService {

    override suspend fun getArticleList(): List<Article> {
        delay(1000) // 模拟网络延迟
        return listOf(
            Article(
                id = 1,
                title = "Android MVVM Demo",
                summary = "这是一个用于面试的 MVVM 示例项目",
                content = "这里是文章详情内容。主要展示列表、详情、ViewModel、Repository 分层。",
                author = "Tom",
                publishTime = "2026-04-07"
            ),
            Article(
                id = 2,
                title = "Repository 为什么要存在",
                summary = "Repository 负责统一管理数据来源",
                content = "Repository 可以把网络、本地缓存封装起来，对上层隐藏数据获取细节。",
                author = "Jerry",
                publishTime = "2026-04-07"
            ),
            Article(
                id = 3,
                title = "如何讲清楚启动优化",
                summary = "延迟初始化、异步化、主线程减负",
                content = "启动优化的核心是减少主线程阻塞，拆分初始化任务，避免 Application 中做重活。",
                author = "Alice",
                publishTime = "2026-04-07"
            )
        )
    }
}