import Querying.queryGithubApiByUsername
import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.Await
import scala.concurrent.duration._
import scala.io.StdIn

@main
def main(): Unit = {
  println("Enter GitHub username:")
  val username = StdIn.readLine()

  val user = queryGithubApiByUsername(username)

  val result = user.map(u => printf(s"User: $u"))

  Await.result(result, 10.seconds)
}
