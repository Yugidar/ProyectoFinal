package com.example.data_core.firebase

import com.google.firebase.firestore.FirebaseFirestore

class FireBaseFuncService(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {

    //La coleccion va a ser un fetch de todos los datos
    private val collection= firestore.collection("users")

    //Lo ideal seria tener aqui todas las funciones pero aun no las ponemos por que aun no existen

    /*
    suspend fun uploadCita(cita: Cita)}
    collection.document(cita.id).set(cita.toMap()).await




     */


}