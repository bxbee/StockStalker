package com.example.chatkro

data class Stock(val symbol: String, val company: String, val price: Int)

val sampleStocks = listOf(
    Stock("TCS", "Tata Consultancy Services", 3500),
    Stock("INFY", "Infosys", 1500),
    Stock("RELIANCE", "Reliance Industries", 1250),
    Stock("HDFCBANK", "HDFC Bank", 900),
    Stock("ITC", "ITC Limited", 420),
    Stock("SBIN", "State Bank of India", 800)
)

fun searchStocks(query: String): List<Stock> {
    val text = query.trim()
    return sampleStocks.filter { stock ->
        stock.symbol.contains(text, ignoreCase = true) ||
            stock.company.contains(text, ignoreCase = true)
    }
}
