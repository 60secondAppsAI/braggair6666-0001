import http from "../http-common"; 

class GuestProfileService {
  getAllGuestProfiles(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/guestProfile/guestProfiles`, searchDTO);
  }
 

  get(guestProfileId) {
    return this.getRequest(`/guestProfile/${guestProfileId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/guestProfile?field=${matchData}`, null);
  }

  addGuestProfile(data) {
    return http.post("/guestProfile/addGuestProfile", data);
  }

  update(data) {
  	return http.post("/guestProfile/updateGuestProfile", data);
  }
  
  uploadImage(data,guestProfileId) {
  	return http.postForm("/guestProfile/uploadImage/"+guestProfileId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new GuestProfileService();
