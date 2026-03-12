package com.dailyquotes.app.data.fallback

import com.dailyquotes.app.domain.model.Quote
import kotlin.random.Random

object FallbackQuotes {
    private val quotes = listOf(
        Quote("fallback_1", "The only way to do great work is to love what you do.", "Steve Jobs", listOf("inspirational")),
        Quote("fallback_2", "Innovation distinguishes between a leader and a follower.", "Steve Jobs", listOf("leadership")),
        Quote("fallback_3", "Your time is limited, don't waste it living someone else's life.", "Steve Jobs", listOf("life")),
        Quote("fallback_4", "Stay hungry, stay foolish.", "Steve Jobs", listOf("wisdom")),
        Quote("fallback_5", "The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt", listOf("dreams")),
        Quote("fallback_6", "It is during our darkest moments that we must focus to see the light.", "Aristotle", listOf("inspirational")),
        Quote("fallback_7", "The only impossible journey is the one you never begin.", "Tony Robbins", listOf("motivation")),
        Quote("fallback_8", "Success is not final, failure is not fatal: it is the courage to continue that counts.", "Winston Churchill", listOf("success")),
        Quote("fallback_9", "Believe you can and you're halfway there.", "Theodore Roosevelt", listOf("belief")),
        Quote("fallback_10", "The only limit to our realization of tomorrow will be our doubts of today.", "Franklin D. Roosevelt", listOf("motivation")),
        Quote("fallback_11", "Act as if what you do makes a difference. It does.", "William James", listOf("inspirational")),
        Quote("fallback_12", "Success usually comes to those who are too busy to be looking for it.", "Henry David Thoreau", listOf("success")),
        Quote("fallback_13", "Don't watch the clock; do what it does. Keep going.", "Sam Levenson", listOf("persistence")),
        Quote("fallback_14", "The best time to plant a tree was 20 years ago. The second best time is now.", "Chinese Proverb", listOf("wisdom")),
        Quote("fallback_15", "Whether you think you can or you think you can't, you're right.", "Henry Ford", listOf("mindset")),
        Quote("fallback_16", "The only person you are destined to become is the person you decide to be.", "Ralph Waldo Emerson", listOf("self-improvement")),
        Quote("fallback_17", "Everything you've ever wanted is on the other side of fear.", "George Addair", listOf("courage")),
        Quote("fallback_18", "Fall seven times and stand up eight.", "Japanese Proverb", listOf("resilience")),
        Quote("fallback_19", "What lies behind us and what lies before us are tiny matters compared to what lies within us.", "Ralph Waldo Emerson", listOf("wisdom")),
        Quote("fallback_20", "Strive not to be a success, but rather to be of value.", "Albert Einstein", listOf("success")),
        Quote("fallback_21", "I attribute my success to this: I never gave or took any excuse.", "Florence Nightingale", listOf("success")),
        Quote("fallback_22", "You miss 100% of the shots you don't take.", "Wayne Gretzky", listOf("motivation")),
        Quote("fallback_23", "The most difficult thing is the decision to act, the rest is merely tenacity.", "Amelia Earhart", listOf("action")),
        Quote("fallback_24", "Every strike brings me closer to the next home run.", "Babe Ruth", listOf("persistence")),
        Quote("fallback_25", "Definiteness of purpose is the starting point of all achievement.", "W. Clement Stone", listOf("goals")),
        Quote("fallback_26", "Life is 10% what happens to me and 90% of how I react to it.", "Charles Swindoll", listOf("life")),
        Quote("fallback_27", "The only way to achieve the impossible is to believe it is possible.", "Charles Kingsleigh", listOf("belief")),
        Quote("fallback_28", "What we think, we become.", "Buddha", listOf("mindset")),
        Quote("fallback_29", "An unexamined life is not worth living.", "Socrates", listOf("wisdom")),
        Quote("fallback_30", "Eighty percent of success is showing up.", "Woody Allen", listOf("success")),
        Quote("fallback_31", "I am not a product of my circumstances. I am a product of my decisions.", "Stephen Covey", listOf("empowerment")),
        Quote("fallback_32", "The best revenge is massive success.", "Frank Sinatra", listOf("success")),
        Quote("fallback_33", "People who are crazy enough to think they can change the world, are the ones who do.", "Rob Siltanen", listOf("change")),
        Quote("fallback_34", "Do not wait to strike till the iron is hot; but make it hot by striking.", "William Butler Yeats", listOf("action")),
        Quote("fallback_35", "Don't be afraid to give up the good to go for the great.", "John D. Rockefeller", listOf("ambition")),
        Quote("fallback_36", "I find that the harder I work, the more luck I seem to have.", "Thomas Jefferson", listOf("work")),
        Quote("fallback_37", "If you are not willing to risk the usual, you will have to settle for the ordinary.", "Jim Rohn", listOf("risk")),
        Quote("fallback_38", "Trust because you are willing to accept the risk, not because it's safe or certain.", "Anonymous", listOf("trust")),
        Quote("fallback_39", "All progress takes place outside the comfort zone.", "Michael John Bobak", listOf("growth")),
        Quote("fallback_40", "You are never too old to set another goal or to dream a new dream.", "C.S. Lewis", listOf("dreams")),
        Quote("fallback_41", "It does not matter how slowly you go as long as you do not stop.", "Confucius", listOf("persistence")),
        Quote("fallback_42", "Everything has beauty, but not everyone can see.", "Confucius", listOf("wisdom")),
        Quote("fallback_43", "How wonderful it is that nobody need wait a single moment before starting to improve the world.", "Anne Frank", listOf("change")),
        Quote("fallback_44", "Life is really simple, but we insist on making it complicated.", "Confucius", listOf("life")),
        Quote("fallback_45", "May you live every day of your life.", "Jonathan Swift", listOf("life")),
        Quote("fallback_46", "Life itself is the most wonderful fairy tale.", "Hans Christian Andersen", listOf("life")),
        Quote("fallback_47", "Do not let making a living prevent you from making a life.", "John Wooden", listOf("balance")),
        Quote("fallback_48", "Go confidently in the direction of your dreams. Live the life you have imagined.", "Henry David Thoreau", listOf("dreams")),
        Quote("fallback_49", "When I stand before God at the end of my life, I would hope that I would not have a single bit of talent left and could say, I used everything you gave me.", "Erma Bombeck", listOf("life")),
        Quote("fallback_50", "The two most important days in your life are the day you are born and the day you find out why.", "Mark Twain", listOf("purpose"))
    )

    fun getRandomQuote(excludeIds: List<String> = emptyList()): Quote {
        // Filter out recently shown quotes
        val availableQuotes = if (excludeIds.isNotEmpty()) {
            quotes.filter { it.id !in excludeIds }
        } else {
            quotes
        }

        // If all quotes are excluded, just return a random one anyway
        val quotesToChooseFrom = if (availableQuotes.isEmpty()) quotes else availableQuotes

        return quotesToChooseFrom[Random.nextInt(quotesToChooseFrom.size)]
    }

    fun getAllQuotes(): List<Quote> {
        return quotes
    }
}
