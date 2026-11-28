package org.agastya.api

import jakarta.validation.Valid
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import org.springframework.web.server.ResponseStatusException

data class VolunteerRequest(@field:NotBlank val fullName:String, @field:Email val email:String,
    val phone:String="", @field:NotBlank val interest:String, val message:String="")

@RestController @RequestMapping("/api/volunteers")
class VolunteerController(private val repo: VolunteerRepository) {
    @PostMapping fun submit(@Valid @RequestBody req:VolunteerRequest) = repo.save(VolunteerApplicationEntity(
        fullName=req.fullName,email=req.email,phone=req.phone,interest=req.interest,message=req.message))
    @GetMapping fun list() = repo.findAll() // protect with admin auth before production
}
@RestController @RequestMapping("/api/news")
class NewsController(private val repo:NewsRepository) {
    @GetMapping fun published() = repo.findAll().filter { it.published }
    @PostMapping fun create(@RequestBody item:NewsPostEntity) = repo.save(item)
    @PutMapping("/{id}") fun update(@PathVariable id:Long,@RequestBody item:NewsPostEntity):NewsPostEntity {
        if(!repo.existsById(id)) throw ResponseStatusException(HttpStatus.NOT_FOUND)
        item.id=id; return repo.save(item)
    }
    @DeleteMapping("/{id}") fun delete(@PathVariable id:Long) = repo.deleteById(id)
}
@RestController @RequestMapping("/api/gallery")
class GalleryController(private val repo:GalleryRepository) {
    @GetMapping fun published() = repo.findAll().filter { it.published }
    @PostMapping fun create(@RequestBody item:GalleryItemEntity) = repo.save(item)
    @PutMapping("/{id}") fun update(@PathVariable id:Long,@RequestBody item:GalleryItemEntity):GalleryItemEntity {
        if(!repo.existsById(id)) throw ResponseStatusException(HttpStatus.NOT_FOUND)
        item.id=id; return repo.save(item)
    }
    @DeleteMapping("/{id}") fun delete(@PathVariable id:Long) = repo.deleteById(id)
}
@RestController @RequestMapping("/api/donations")
class DonationController {
    @PostMapping("/order") fun createOrder(@RequestBody req:DonationOrderRequest):Map<String,String> {
        if(req.amountPaise < 100) throw ResponseStatusException(HttpStatus.BAD_REQUEST,"Minimum amount is ₹1")
        // TODO: Create provider order using server-side credentials. Never trust client amount or expose keys.
        return mapOf("status" to "PAYMENT_PROVIDER_NOT_CONFIGURED", "message" to "Configure Razorpay credentials and server-side order creation.")
    }
}
data class DonationOrderRequest(val amountPaise:Int, val currency:String="INR")
