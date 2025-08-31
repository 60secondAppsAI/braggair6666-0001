
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Communications</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalCommunications = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalCommunications">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Communication</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="CommunicationId" type="text" placeholder="Enter CommunicationId" v-model="communicationToAdd.communicationId"></base-input>
  <base-input label="SenderId" type="text" placeholder="Enter SenderId" v-model="communicationToAdd.senderId"></base-input>
  <base-input label="ReceiverId" type="text" placeholder="Enter ReceiverId" v-model="communicationToAdd.receiverId"></base-input>
  <base-input label="Message" type="text" placeholder="Enter Message" v-model="communicationToAdd.message"></base-input>
  <base-input label="SentDate" type="text" placeholder="Enter SentDate" v-model="communicationToAdd.sentDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Communications</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="communications" :row-key="record => record.CommunicationId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="communicationId" slot-scope="dataIndex">
	              	<router-link  :to="`/communication/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <CommunicationPictureView :communications="communications" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import CommunicationService from "../services/CommunicationService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import CommunicationPictureView from './CommunicationPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const communicationsColumns = [
  "communicationId",
  "communicationId"
]

export default {
  props: {
    communications: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    CommunicationPictureView
  },

  data() {
    return {
      modalCommunications: false,
        isTableView: false,

      columns: [
        {
          title: 'Communication Id',
		dataIndex: 'communicationId',
          visible: true,
          scopedSlots: { customRender: 'communicationId' },
          sorter: true
          //sorter: (a, b) => a.communicationId - b.communicationId,
          //sorter: (a, b) => a.communicationId.localeCompare(b.communicationId),
        },
        {
          title: 'Sender Id',
		dataIndex: 'senderId',
          visible: true,
          scopedSlots: { customRender: 'senderId' },
          sorter: true
          //sorter: (a, b) => a.senderId - b.senderId,
          //sorter: (a, b) => a.senderId.localeCompare(b.senderId),
        },
        {
          title: 'Receiver Id',
		dataIndex: 'receiverId',
          visible: true,
          scopedSlots: { customRender: 'receiverId' },
          sorter: true
          //sorter: (a, b) => a.receiverId - b.receiverId,
          //sorter: (a, b) => a.receiverId.localeCompare(b.receiverId),
        },
        {
          title: 'Message',
		dataIndex: 'message',
          visible: true,
          scopedSlots: { customRender: 'message' },
          sorter: true
          //sorter: (a, b) => a.message - b.message,
          //sorter: (a, b) => a.message.localeCompare(b.message),
        },
        {
          title: 'Sent Date',
		dataIndex: 'sentDate',
          visible: true,
          scopedSlots: { customRender: 'sentDate' },
          sorter: true
          //sorter: (a, b) => a.sentDate - b.sentDate,
          //sorter: (a, b) => a.sentDate.localeCompare(b.sentDate),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} communications`,
			},

			communications: [],
			communicationToAdd: {},

			communicationsTable: {
				columns: [...communicationsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'communicationId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForCommunicationsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderCommunicationsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let communicationsTableData = [];
			for (let i = 0; i < this.communications.length; i++) {
				communicationsTableData.push({
					id: i,
					communicationId: this.communications[i].communicationId,
					communicationId: this.communications[i].communicationId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-communications', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToPropertyDetail(id) {
	      this.$router.push({ name: 'PropertyDetail', params: { propertyId: id.toString() }})
	    },
	    routingToHostDetail(id) {
	      this.$router.push({ name: 'HostDetail', params: { hostId: id.toString() }})
	    },
	    routingToGuestDetail(id) {
	      this.$router.push({ name: 'GuestDetail', params: { guestId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToAmenityDetail(id) {
	      this.$router.push({ name: 'AmenityDetail', params: { amenityId: id.toString() }})
	    },
	    routingToPhotoDetail(id) {
	      this.$router.push({ name: 'PhotoDetail', params: { photoId: id.toString() }})
	    },
	    routingToLocationDetail(id) {
	      this.$router.push({ name: 'LocationDetail', params: { locationId: id.toString() }})
	    },
	    routingToCancellationPolicyDetail(id) {
	      this.$router.push({ name: 'CancellationPolicyDetail', params: { cancellationPolicyId: id.toString() }})
	    },
	    routingToCalendarDetail(id) {
	      this.$router.push({ name: 'CalendarDetail', params: { calendarId: id.toString() }})
	    },
	    routingToGuestProfileDetail(id) {
	      this.$router.push({ name: 'GuestProfileDetail', params: { guestProfileId: id.toString() }})
	    },
	    routingToHostProfileDetail(id) {
	      this.$router.push({ name: 'HostProfileDetail', params: { hostProfileId: id.toString() }})
	    },
	    routingToComplaintDetail(id) {
	      this.$router.push({ name: 'ComplaintDetail', params: { complaintId: id.toString() }})
	    },
	    routingToCommunicationDetail(id) {
	      this.$router.push({ name: 'CommunicationDetail', params: { communicationId: id.toString() }})
	    },
	    routingToPromotionDetail(id) {
	      this.$router.push({ name: 'PromotionDetail', params: { promotionId: id.toString() }})
	    },
	    routingToCategoryDetail(id) {
	      this.$router.push({ name: 'CategoryDetail', params: { categoryId: id.toString() }})
	    },
	    routingToTransactionDetail(id) {
	      this.$router.push({ name: 'TransactionDetail', params: { transactionId: id.toString() }})
	    },
	    routingToInquiryDetail(id) {
	      this.$router.push({ name: 'InquiryDetail', params: { inquiryId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalCommunications = false;
	
	      const currentDate = new Date().getTime();
	      this.communicationToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.communicationToAdd);
	      console.log(jsonData);
	      
	      const res = await CommunicationService.addCommunication(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderCommunicationsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.communication-link {
	color: #11ba81;
}

</style>
