package org.agastya.api
import org.springframework.data.jpa.repository.JpaRepository
interface VolunteerRepository: JpaRepository<VolunteerApplicationEntity, Long>
interface NewsRepository: JpaRepository<NewsPostEntity, Long>
interface GalleryRepository: JpaRepository<GalleryItemEntity, Long>
