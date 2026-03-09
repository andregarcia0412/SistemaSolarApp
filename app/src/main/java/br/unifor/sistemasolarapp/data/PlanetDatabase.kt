package br.unifor.sistemasolarapp.data

import br.unifor.sistemasolarapp.R

object PlanetDatabase {

    private val planets: List<Planet> = listOf(
        Planet(
            id = 1,
            name ="Mercúrio",
            description = "Mercúrio é o menor e mais interno planeta do Sistema Solar, orbitando o Sol a cada 87,969 dias terrestres. A sua órbita tem a maior excentricidade e o seu eixo apresenta a menor inclinação em relação ao plano da órbita dentre todos os planetas do Sistema Solar.",
            photo = R.drawable.mercurio
        ),
        Planet(
            id = 2,
            name ="Vênus",
            description = "Vênus é o segundo planeta a partir do Sol. É frequentemente chamado de \"gêmeo\" ou \"irmão\" da Terra entre os planetas do Sistema Solar, por sua órbita ser a mais próxima da da Terra, por ambos serem planetas telúricos e por terem tamanho, massa e gravidade superficial muito semelhantes e quase iguais",
            photo = R.drawable.venus
        ),
        Planet(
            id = 3,
            name ="Terra",
            description = "Terra é o terceiro planeta mais próximo do Sol, o mais denso e o quinto maior dos oito planetas do Sistema Solar. É também o maior dos quatro planetas telúricos. É por vezes designada como Mundo ou Planeta Azul.",
            photo = R.drawable.terra
        ),
        Planet(
            id = 4,
            name ="Marte",
            description = "Marte é o quarto planeta a partir do Sol, o segundo menor do Sistema Solar, atrás apenas de Mercúrio. Batizado em homenagem a divindade romana da guerra, muitas vezes é descrito como o \"Planeta Vermelho\", porque o óxido de ferro predominante em sua superfície lhe dá uma aparência avermelhada.",
            photo = R.drawable.marte
        ),
        Planet(
            id = 5,
            name ="Júpiter",
            description = "Júpiter é o maior planeta do Sistema Solar, tanto em diâmetro quanto em massa, e é o quinto mais próximo do Sol. Possui menos de um milésimo da massa solar, contudo tem 2,5 vezes a massa de todos os outros planetas em conjunto.",
            photo = R.drawable.jupiter
        ),
        Planet(
            id = 6,
            name ="Saturno",
            description = "Saturno é o sexto planeta a partir do Sol e o segundo maior do Sistema Solar , depois de Júpiter . É um gigante gasoso , com um raio médio cerca de 9 vezes maior que o da Terra.",
            photo = R.drawable.saturno
        ),
        Planet(
            id = 7,
            name ="Urano",
            description = "Urano (português brasileiro) ou Úrano (português europeu) é o sétimo planeta a partir do Sol, o terceiro maior e o quarto mais massivo dos oito planetas do Sistema Solar. Foi nomeado em homenagem ao deus grego do céu, Urano. ",
            photo = R.drawable.urano
        ),
    )

    fun getPlanets(): List<Planet> = planets

    fun getPlanetById(id:Int): Planet? = planets.find { it.id == id }

}