package academy.learnprogramming.textadventure

import java.io.File


fun readLocationInfo(): Map<Int, Location> {

    val locations = mutableMapOf<Int, Location>()

    // 'it' is the implicit parameter name for single-parameter lambda functions in Kotlin
    // forEachLine provides each line from the file as 'it' parameter
    File("locations_big.txt").reader().forEachLine {
        
        val tokensList = it.split("`");

        val location = Location(tokensList[0].toInt(), tokensList[1]);
        locations[location.locationID] = location;
    }

    // 'it' is the implicit parameter name for single-parameter lambda functions in Kotlin
    // forEachLine provides each line from the file as 'it' parameter
    File("directions_big.txt").reader().forEachLine {
        val tokensList = it.split(",");
        locations[tokensList[0].toInt()]?.addExit(tokensList[1], tokensList[2].toInt())
    }
    return locations

}