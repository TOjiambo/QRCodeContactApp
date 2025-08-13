package com.example.qrcodecontactapp.data

import com.example.qrcodecontactapp.model.Profile

class ProfileRepository(private val dao: ProfileDao) {

    suspend fun insert(profile: Profile) = dao.insert(profile)
    suspend fun update(profile: Profile) = dao.update(profile)
    suspend fun delete(profile: Profile) = dao.delete(profile)
    suspend fun getAll() = dao.getAll()
    suspend fun getById(id: Int) = dao.getById(id)
}
