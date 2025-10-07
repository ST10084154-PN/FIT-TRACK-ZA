package za.co.fittrack.auth

import android.content.Context
import com.google.firebase.auth.FirebaseAuth

object FirebaseAuthHelper {
    private val auth = FirebaseAuth.getInstance()

    fun isSignedIn() = auth.currentUser != null

    fun getUserId(): String? = auth.currentUser?.uid

    // Placeholder functions - implement callbacks in real app
    fun signInWithEmail(email: String, password: String, onComplete: (Boolean, String?)->Unit) {
        // TODO: implement firebase sign-in using auth.signInWithEmailAndPassword(...)
        onComplete(false, "Not implemented")
    }

    fun registerWithEmail(email: String, password: String, onComplete: (Boolean, String?)->Unit) {
        // TODO: implement firebase registration
        onComplete(false, "Not implemented")
    }

    fun signOut() = auth.signOut()
}
