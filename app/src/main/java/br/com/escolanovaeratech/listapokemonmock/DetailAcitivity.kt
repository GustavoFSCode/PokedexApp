package br.com.escolanovaeratech.listapokemonmock

import android.content.Context
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import br.com.escolanovaeratech.listapokemonmock.data.PokemonMock

class DetailAcitivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.WHITE)
        )
        setContentView(R.layout.activity_detail_acitivity)
        val detailContent = findViewById<View>(R.id.detailContent)
        val contentPaddingBottom = detailContent.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(left = systemBars.left, top = systemBars.top, right = systemBars.right)
            detailContent.updatePadding(bottom = contentPaddingBottom + systemBars.bottom)
            insets
        }

        // Find Pokemon by id
        val pokemonId = intent.getIntExtra(EXTRA_POKEMON_ID, 0)
        val pokemonModel = PokemonMock.findById(pokemonId)

        findViewById<ImageView>(R.id.backButton).setOnClickListener {
            finish()
        }

        val txtName = findViewById<TextView>(R.id.txtName)
        val txtDescription = findViewById<TextView>(R.id.txtDescription)
        val imgPokemon = findViewById<ImageView>(R.id.imagePokemon)
        val txtHeight = findViewById<TextView>(R.id.txtHeight)
        val txtWeight = findViewById<TextView>(R.id.txtWeight)
        val txtNumber = findViewById<TextView>(R.id.txtNumber)
        val typesContainer = findViewById<LinearLayout>(R.id.typeContainer)
        val main = findViewById<ConstraintLayout>(R.id.main)
        val statsContainer = findViewById<LinearLayout>(R.id.statsContainer)

        if (pokemonModel != null) {
            txtName.text = pokemonModel.name
            txtDescription.text = pokemonModel.description
            imgPokemon.setImageResource(pokemonModel.imageRes)
            txtHeight.text = getString(
                R.string.pokemon_height_value,
                pokemonModel.heightMeters.toString().replace('.', ',')
            )
            txtWeight.text = getString(R.string.pokemon_weight_value, pokemonModel.weightKg.toString())
            txtNumber.text = pokemonModel.pokedexNumber

            //get main color
            val headerColor = ContextCompat.getColor(this, pokemonModel.types.first().colorRes)
            main.setBackgroundColor(headerColor)


            // Bind types
            val inflater = LayoutInflater.from(this)
            pokemonModel.types.forEach { type ->
                val chip = inflater.inflate(
                    R.layout.view_detail_type_chip,
                    typesContainer,
                    false
                ) as TextView
                chip.text = type.displayName
                val color = ContextCompat.getColor(this, type.colorRes)
                chip.background = chip.background.mutate().also { it.setTint(color) }
                chip.setTextColor(Color.WHITE)
                typesContainer.addView(chip)
            }

            // bind stats
            statsContainer.removeAllViews()

            val stats = listOf(
                Triple(getString(R.string.stat_hp), pokemonModel.hp, R.color.stat_hp),
                Triple(getString(R.string.stat_attack), pokemonModel.attack, R.color.stat_attack),
                Triple(
                    getString(R.string.stat_defense),
                    pokemonModel.defense,
                    R.color.stat_defense
                ),
                Triple(
                    getString(R.string.stat_special_attack),
                    pokemonModel.specialAttack,
                    R.color.stat_special_attack
                ),
                Triple(
                    getString(R.string.stat_special_defense),
                    pokemonModel.specialDefense,
                    R.color.stat_special_defense
                ),
                Triple(getString(R.string.stat_speed), pokemonModel.speed, R.color.stat_speed)
            )

            stats.forEach { (label, value, colorRes) ->
                val row = inflater.inflate(R.layout.view_start_row, statsContainer, false)
                val txtStatLabel = row.findViewById<TextView>(R.id.txtStatLabel)
                val txtStatValue = row.findViewById<TextView>(R.id.txtStatValue)
                val pbStatus = row.findViewById<ProgressBar>(R.id.pbStatus)
                txtStatLabel.text = label
                txtStatValue.text = value.toString()
                pbStatus.progressTintList = ColorStateList.valueOf(ContextCompat.getColor(this, colorRes))
                pbStatus.progress = value
                statsContainer.addView(row)
            }
        }
    }

    companion object {
        private const val EXTRA_POKEMON_ID = "POKEMON_ID"

        fun createIntent(context: Context, pokemonId: Int): Intent {
            return Intent(context, DetailAcitivity::class.java).apply {
                putExtra(EXTRA_POKEMON_ID, pokemonId)
            }
        }

    }
}
