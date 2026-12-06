db.createCollection("notification",{
    validator:{
        $jsonSchema:{
            required:['name','price'],
            properties:{
                name:{
                    bsonType:'string',
                    description: 'must be a string and required'
                },
                price:{
                    bsonType:'number',
                    description: 'must be number and required'
                  
                }
            }
        }

    },
    validationAction: 'error'


})

db.runCommand({
    collMod: 'notification',
    validator:{
        $jsonSchema:{
            required:['name','price','author'],
            properties:{
                name:{
                    bsonType:'string',
                    description: 'must be a string and required'
                },
                price:{
                    bsonType:'number',
                    description: 'must be number and required'
                  
                },
                author:{
                    bsonType:'array',
                    description: 'must be an array and is required',
                    items:{
                        bsonType:'object',
                        required:['name','email'],
                        properties:{
                            name:{
                                bsonType:'string'
                            },
                            email:{
                                bsonType:'string'
                            }

                        }
                    }
                }
            }
        }

    },
    validationAction: 'error'

 
})

db.notification.insert({name:"Way of Men", price:300.20, author:[{name:"David",email:""}]})