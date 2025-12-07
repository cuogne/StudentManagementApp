import io.realm.kotlin.types.RealmObject
import io.realm.kotlin.types.annotations.PrimaryKey
import org.mongodb.kbson.ObjectId

open class Student(
    @PrimaryKey
    var _id: ObjectId = ObjectId(),
    var name: String = "",
    var idClass: String = "",
    var date: String = "",
    var gender: String = "",
) : RealmObject {
    constructor() : this(ObjectId(), "", "", "", "")
}
