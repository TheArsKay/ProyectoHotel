package com.example.proyectohotel

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HotelAdapter(private val hoteles: List<Hotel>) :
    RecyclerView.Adapter<HotelAdapter.HotelViewHolder>() {

    class HotelViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nombre: TextView = view.findViewById(R.id.tvNombreHotel)
        val descripcion: TextView = view.findViewById(R.id.tvDescripcionHotel)
        val precio: TextView = view.findViewById(R.id.tvPrecioHotel)
        val imagen: ImageView = view.findViewById(R.id.imgHotel)
        val verMas: TextView = view.findViewById(R.id.tvVerMas)
        val star1: ImageView = view.findViewById(R.id.star1)
        val star2: ImageView = view.findViewById(R.id.star2)
        val star3: ImageView = view.findViewById(R.id.star3)
        val star4: ImageView = view.findViewById(R.id.star4)
        val star5: ImageView = view.findViewById(R.id.star5)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HotelViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_hotel, parent, false)
        return HotelViewHolder(view)
    }

    override fun onBindViewHolder(holder: HotelViewHolder, position: Int) {
        val hotel = hoteles[position]

        // Asignar datos del hotel
        holder.nombre.text = hotel.nombre
        holder.descripcion.text = hotel.descripcion
        holder.precio.text = hotel.precio

        // Mostrar solo la PRIMERA imagen en la lista
        if (hotel.imagenes.isNotEmpty()) {
            holder.imagen.setImageResource(hotel.imagenes[0])
        }

        // Configurar estrellas según el rating
        val stars = listOf(holder.star1, holder.star2, holder.star3, holder.star4, holder.star5)
        stars.forEachIndexed { index, star ->
            if (index < hotel.estrellas) {
                star.setImageResource(android.R.drawable.star_big_on)
            } else {
                star.setImageResource(android.R.drawable.star_big_off)
            }
        }

        holder.verMas.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetalleHotelActivity::class.java)
            intent.putExtra("NOMBRE_HOTEL", hotel.nombre)
            intent.putExtra("DESCRIPCION", hotel.descripcion)
            intent.putExtra("ESTRELLAS", hotel.estrellas)
            intent.putExtra("PRECIO", hotel.precio)
            intent.putExtra("IMAGENES", hotel.imagenes.toIntArray()) // ← Pasar TODAS las imágenes
            intent.putExtra("UBICACION", obtenerUbicacion(hotel.nombre))
            context.startActivity(intent)
        }

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetalleHotelActivity::class.java)
            intent.putExtra("NOMBRE_HOTEL", hotel.nombre)
            intent.putExtra("DESCRIPCION", hotel.descripcion)
            intent.putExtra("ESTRELLAS", hotel.estrellas)
            intent.putExtra("PRECIO", hotel.precio)
            intent.putExtra("IMAGENES", hotel.imagenes.toIntArray())
            intent.putExtra("UBICACION", obtenerUbicacion(hotel.nombre))
            context.startActivity(intent)
        }
    }

    private fun obtenerUbicacion(nombreHotel: String): String {
        return when {
            nombreHotel.contains("Arequipa", ignoreCase = true) -> "Plaza Bolívar s/n Urb. Selva Alegre, Arequipa - Perú"
            nombreHotel.contains("Lima", ignoreCase = true) -> "Av. José Larco 1301, Miraflores, Lima - Perú"
            nombreHotel.contains("Cusco", ignoreCase = true) -> "Plaza de Armas, Cusco - Perú"
            nombreHotel.contains("Ica", ignoreCase = true) -> "Av. La Angostura 355, Ica - Perú"
            nombreHotel.contains("Tumbes", ignoreCase = true) -> "Av. Tumbes 317, Tumbes - Perú"
            else -> "Centro de la ciudad"
        }
    }

    override fun getItemCount() = hoteles.size
}