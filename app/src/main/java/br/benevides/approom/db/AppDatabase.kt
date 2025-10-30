package br.benevides.approom.db

import androidx.room.Database
import androidx.room.RoomDatabase
import br.benevides.approom.dao.UserDao
import br.benevides.approom.model.User

@Database(entities = [User::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}