========================How API works in backend=====================

                        Controller (Api endpoints defined)
                            |
                        Service Layer (Business Logic)
                            |
                        Repository (Interface between servicelayer and Database) 
                            |
                        Database  (Data is stored)

    -> Flow can be from top to bottom or bottom to top 





========================Why DTO is used ,how it will benefit from Model=====

DTO (Data Trasnfer Object)


-> Earlier what we have code is using Model as the db communication from service ,as well as external world but we don't want to use all fields and expose to external world ,so we will use
DTO to interact with external world ,now it will be easy to maintain only required fields


                                    RegisterRequest    UserResponse
                                           |                |
                                                Controller  
                                                    |
                                                  Service
                                                    |
                                                  Model(User)
                                                    | 
                                                  Database

============================Annotations=========================

1)  @CreationTimestamp for one time entry for Timestamp in db
2)  @UpdateTimestamp for update time entry if alredy exist in db



