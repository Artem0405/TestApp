package com.example.feature_courses.ui.adapter

import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.data.remote.model.Course
import com.example.feature_courses.R
import com.hannesdorfmann.adapterdelegates4.dsl.adapterDelegate

fun courseAdapterDelegate(onFavoriteClick: (Course) -> Unit) =
    adapterDelegate<Course, Any>(R.layout.item_course) {
        val courseImage: ImageView = findViewById(R.id.iv_course_image)
        val favoriteButton: ImageButton = findViewById(R.id.ib_favorite)
        val rate: TextView = findViewById(R.id.tv_course_rate)
        val date: TextView = findViewById(R.id.tv_course_date)
        val title: TextView = findViewById(R.id.tv_course_title)
        val description: TextView = findViewById(R.id.tv_course_description)
        val price: TextView = findViewById(R.id.tv_course_price)
        favoriteButton.setOnClickListener {
            onFavoriteClick(item)
        }

        bind {
            title.text = item.title
            description.text = item.text
            rate.text = item.rate.toString()
            date.text = item.startDate
            price.text = "${item.price} ₽"

            Glide.with(itemView)
                .load("https://loremflickr.com/640/360/nature?random=${item.id}")
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(courseImage)

            if (item.hasLike) {
                favoriteButton.setImageResource(R.drawable.ic_bookmark_filled_24)
                favoriteButton.setColorFilter(
                    ContextCompat.getColor(context, R.color.main_accent_green)
                )
            } else {
                favoriteButton.setImageResource(R.drawable.ic_bookmark_border_24)
                favoriteButton.setColorFilter(
                    ContextCompat.getColor(context, R.color.main_text_primary)
                )
            }
        }
    }
