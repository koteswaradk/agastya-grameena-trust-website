package org.agastya.api

import jakarta.persistence.*
import java.time.Instant

@Entity @Table(name="volunteer_applications")
class VolunteerApplicationEntity(
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) var id: Long? = null,
    var fullName: String = "", var email: String = "", var phone: String = "",
    var interest: String = "", @Column(length=2000) var message: String = "",
    var submittedAt: Instant = Instant.now(), var status: String = "NEW"
)
@Entity @Table(name="news_posts")
class NewsPostEntity(
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) var id: Long? = null,
    var titleEn: String = "", var titleKn: String = "", @Column(length=6000) var bodyEn: String = "",
    @Column(length=6000) var bodyKn: String = "", var published: Boolean = false,
    var createdAt: Instant = Instant.now()
)
@Entity @Table(name="gallery_items")
class GalleryItemEntity(
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) var id: Long? = null,
    var titleEn: String = "", var titleKn: String = "", var imageUrl: String = "",
    var category: String = "", var published: Boolean = false, var createdAt: Instant = Instant.now()
)
