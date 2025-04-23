// Simulating a data source
class UserData {
    getUser(id) {
        // Simulate fetching user data
        return {
            id: id,
            firstName: 'John',
            lastName: 'Doe',
            isActive: true
        };
    }
}

module.exports = UserData;
