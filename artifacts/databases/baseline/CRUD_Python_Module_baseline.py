from pymongo import MongoClient



class AnimalShelter(object):

    """ CRUD operations for Animal collection in MongoDB """



    def __init__(self, username, password):

        # Initializing the MongoClient with explicit authSource

        self.client = MongoClient(

            'localhost',

            27017,

            username=username,

            password=password,

            authSource='aac'

        )

        self.database = self.client['aac']

        self.collection = self.database['animals']



    def create(self, data):

        if data is not None:

            insert_result = self.collection.insert_one(data)

            return True if insert_result.acknowledged else False

        else:

            raise Exception("Nothing to save, because data parameter is empty")



    def read(self, query):

        if query is not None:

            cursor = self.collection.find(query, {"_id": False})

            return list(cursor)

        else:

            raise Exception("Nothing to read, because query parameter is empty")



    def update(self, query, update_data):

        if query is not None and update_data is not None:

            result = self.collection.update_many(query, update_data)

            return result.modified_count

        else:

            raise Exception("Query or update data parameter is empty")



    def delete(self, query):

        if query is not None:

            result = self.collection.delete_many(query)

            return result.deleted_count

        else:

            raise Exception("Query parameter is empty") 