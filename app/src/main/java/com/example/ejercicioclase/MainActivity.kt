import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.ejercicioclase.GrabarDatosActivity
import com.example.ejercicioclase.databinding.ActivityMainBinding
import android.content.Intent


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.btnGrabacion.setOnClickListener {
            val intent = Intent(this, GrabarDatosActivity::class.java)
            startActivity(intent)
        }

        binding.btnBusqueda.setOnClickListener {

        }
    }
}