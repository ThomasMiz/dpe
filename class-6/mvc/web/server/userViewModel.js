class UserViewModel {
    constructor(userData) {
        this.fullName = userData.fullName;
        this.status = userData.status;
        this.isLabelEnabled = userData.isLabelEnabled;
        this.labelText = userData.labelText;
    }
}

module.exports = UserViewModel;