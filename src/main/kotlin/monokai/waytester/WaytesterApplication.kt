package monokai.waytester

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class WaytesterApplication

fun main(args: Array<String>) {
    runApplication<WaytesterApplication>(*args)
}
