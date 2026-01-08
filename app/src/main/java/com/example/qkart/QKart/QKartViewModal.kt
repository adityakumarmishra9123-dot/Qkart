package com.example.qkart.QKart

import androidx.lifecycle.ViewModel
import com.example.qkart.modal.QKart
import com.google.firebase.firestore.FirebaseFirestore

class QKartViewModal: ViewModel() {
    private fun saveToFireStoreAndRealTime(note: QKart, onComlete:() -> Unit){
    firestore.collection( collectionPath : "notes").add(note).addOnSuccessListener{
        Doc ->
        }
    }
}