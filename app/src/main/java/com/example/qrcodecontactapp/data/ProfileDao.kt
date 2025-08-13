package com.example.qrcodecontactapp.data


import androidx.room.*
import com.example.qrcodecontactapp.model.Profile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest


@Dao
interface ProfileDao {
    @Insert suspend fun insert(profile: Profile)
    @Update suspend fun update(profile: Profile)
    @Delete suspend fun delete(profile: Profile)

    @Query("SELECT * FROM profiles")
    fun getAll(): Flow<List<Profile>>


    @Query("SELECT * FROM profiles WHERE id = :profileId")
    suspend fun getById(profileId: Int): Profile
}
