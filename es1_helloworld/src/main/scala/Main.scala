
// (!) SCALA understands that you are inside the main by looking at the header:
@main def hello: Unit =
  println("Hello world!")
  println(msg)
  println(msg2)
  // Thus this command will not work if it is not aligned with the  @main header
  println(sum(2,5))
  println(lightSwitch())
  println(lightSwitch(switchOn = true))
  import Example.*                                                                           // <---IMPORT AN OBJECT 2.1
  println(greeting())
  println(greeting("Pietro"))
  println(partyAtHome(124, true))
  println(greetingcasefunction("undefined name"))
  println(greetingcasefunction("Gino"))
  println(greetingcasefunction("Lelio"))
  println(competition1(1))
  println(competition2(2))
  println(anna.age)                                                                               // <--- CALL A CLASS 5
  println(greetingOfAClass(anna))
  import Example2.*
  import TrafficLight.*
  println(drivingSignal(Red))
  println(drivingSignal(Green))
  import Triathlon.*
  println(howManyMetres(Run))
  import UnitedKingdom.*
  println(whereAmI(Scotland))
  println(middleName.getOrElse("").length)                                                            // <--- OPTIONS 8
  println(middleName2.getOrElse("").length)
  println(middleName2.getOrElse(""))
  println(middleName2.map(word => word.toUpperCase))
  /*
  println(mulan.rating.map(rating => rating.googleRatting).getOrElse(""))
  println(mulan.rating.flatMap(rating => rating.googleRatting).getOrElse(""))
  */
  import ExampleLists.*
  println(combinations(List(1,2), List(3,4)))
  println(takeNames(List("Gilberto","Roberta","Samuel","Eros")))
  import FinalExercise.*
  println(nearbyTrips(destination))











// 1) message definitions
def msg = "Look at the scratch_1.sc file,"
def msg2: String = "if you want."

// 2) function
def sum(n1: Int, n2: Int): Int = n1 + n2
def lightSwitch(switchOn: Boolean = false): String = if switchOn then "Light on!" else "Light off!"

// 2.1) CHAPTER 2 CHALLENGE:
// (!) without "s" Scala wont write the value of the variable $name.
object Example {
  def greeting(name: String = "stranger"): String = s"Hi $name!"
}

// 3) if
def partyAtHome(guests: Int, tentAvailable: Boolean): Boolean =
  if guests < 15 then true
  else if tentAvailable && guests < 40 then true
  else false

// 4) criteria
def greetingcasefunction(friend: String): String = friend match
  case "Pietro" | "Gino" => "Hi my friend, long time no see!"
  case "Marco" => "Hi Marco?"
  case "Lelio" => "Hi Lelio"
  // case newFriend => s"hi $newFriend"
  case _ => "Hi what's your name?"

// 4.1) CHAPTER 3 CHALLENGE:
def competition1(result: Int): String =
  if result == 1 then "gold"
  else if result == 2 then "silver"
  else if result == 3 then "bronze"
  else "well done!"

def competition2(result: Int): String = result match
  case 1 => "gold"
  case 2 => "silver"
  case 3 => "bronze"
  case _ => "well done!"

// 5) case classes
case class Person(name: String, age: Int)
val anna: Person = Person("anna", 60)
def greetingOfAClass(person: Person): String = s"Hi ${person.name}"

// 6) enumerations
object Example2 {
  enum TrafficLight:
      case Red, Amber, Green

    import TrafficLight.*
    def drivingSignal(light: TrafficLight): String =
      if light == Red then "Stop!"
      else if light == Amber then "Get ready."
      else "Go!"

    def drivingSignal2(light: TrafficLight): String = light match
      case TrafficLight.Red => "Stop!"
      case TrafficLight.Amber => "Get ready."
      case TrafficLight.Green => "Go!"

// 7) parameter enumerations
  enum Triathlon(val metres: Int):
      case Swim extends Triathlon(400)
      case Cycle extends Triathlon(5000)
      case Run extends Triathlon(2500)

    import Triathlon.*
    def howManyMetres(tri: Triathlon): Int = tri match {
      case swim @ Swim => swim.metres
      case cycle @ Cycle => Cycle.metres
      case run @ Run => run.metres
    }
}

// 7.1) CHAPTER 4 CHALLENGE:
    case class Country(name: String, population: Int)
    def population(country: Country): Int = country.population

    enum UnitedKingdom:
      case England, NorthernIreland, Scotland, Wales
      import UnitedKingdom.*

    def whereAmI(country: UnitedKingdom) = country match {
      case UnitedKingdom.England => "We're in England"
      case UnitedKingdom.NorthernIreland => "We're in Northern Ireland"
      case UnitedKingdom.Scotland => "We're in Scotland"
      case UnitedKingdom.Wales => "We're in Wales"
  }

// 8) options
val middleName: Option[String] = None
val middleName2: Option[String] = Some("Alberto")

// 9) flatmap
case class Rating(googleRatting: Option[Int])
case class Film(name: String, rating: Option[Rating])
val mulan = Film("Mulan", Some(Rating(Some(5))))


// for comprehensions in sbt
/*
val mulan: Film = Film("Mulan", Some(Rating(Some(2),Some(4))))

val averageRating = for{
  rating <- mulan.rating
  googleRating <- rating.googleRatting
  netflixRating <- rating.netflixRating
  averageRating = (googleRating + netflixRating) / 2
} yield(averageRating)
*/

// 9) lists ---> scratch_1 to try some
// compression
object ExampleLists{

  def combinations(xs: List[Int], ys: List[Int]): List[(Int, Int)] =
    for
      x <- xs
      y <- ys
    yield(x,y)
  end combinations

  def takeNames(names: List[String]): List[String] =
    for
      name <- names
      if name.contains("a")
    yield name
  end takeNames
}

// 9.1) FINAL CHAPTER CHALLENGE:
object FinalExercise {
  case class Destination(city: String, journeyTime: Int)

  val destination = List(Destination("London",30), Destination("Oxfort",120), Destination("Edimburgh",420))

  def nearbyTrips(destinations: List[Destination]): List[String] =
    for
      destination <- destinations
      if destination.journeyTime < 130
    yield destination.city
  end nearbyTrips
}







