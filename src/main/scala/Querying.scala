import scala.sys.process.*
import scala.concurrent.*
import scala.concurrent.ExecutionContext.Implicits.global
import scala.language.postfixOps
import com.greenfossil.commons.json.{Json, JsValue}

object Querying {
  private def jsonToGithubUser(json: JsValue): GithubUserSchema = GithubUserSchema(
    login = json.login.as[String],
    id = json.id.as[Long],
    avatar_url = json.avatar_url.as[String],
    url = json.url.as[String],
    html_url = json.html_url.as[String],
    `type` = json.`type`.as[String],
    name = json.name.asOpt[String],
    company = json.company.asOpt[String],
    blog = json.blog.as[String],
    location = json.location.asOpt[String],
    email = json.email.asOpt[String],
    hireable = json.hireable.asOpt[Boolean],
    bio = json.bio.asOpt[String],
    public_repos = json.public_repos.as[Int],
    public_gists = json.public_gists.as[Int],
    followers = json.followers.as[Int],
    following = json.following.as[Int],
    created_at = json.created_at.as[String],
    updated_at = json.updated_at.as[String]
  )

  def queryGithubApiByUsername(username: String): Future[GithubUserSchema] = Future {
    val cmd = s"curl -s https://api.github.com/users/$username"
    val output = cmd.!!
    val json = Json.parse(output)
    jsonToGithubUser(json)
  }
}