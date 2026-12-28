import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeConsumptionFacilityVO, EmeConsumptionFacilityForm, EmeConsumptionFacilityQuery } from '@/api/eme/emeConsumptionFacility/types';

/**
 * 查询应急消防设施列表
 * @param query
 * @returns {*}
 */

export const listEmeConsumptionFacility = (query?: EmeConsumptionFacilityQuery): AxiosPromise<EmeConsumptionFacilityVO[]> => {
  return request({
    url: '/eme/emeConsumptionFacility/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询应急消防设施详细
 * @param id
 */
export const getEmeConsumptionFacility = (id: string | number): AxiosPromise<EmeConsumptionFacilityVO> => {
  return request({
    url: '/eme/emeConsumptionFacility/' + id,
    method: 'get'
  });
};

/**
 * 新增应急消防设施
 * @param data
 */
export const addEmeConsumptionFacility = (data: EmeConsumptionFacilityForm) => {
  return request({
    url: '/eme/emeConsumptionFacility',
    method: 'post',
    data: data
  });
};

/**
 * 修改应急消防设施
 * @param data
 */
export const updateEmeConsumptionFacility = (data: EmeConsumptionFacilityForm) => {
  return request({
    url: '/eme/emeConsumptionFacility',
    method: 'put',
    data: data
  });
};

/**
 * 删除应急消防设施
 * @param id
 */
export const delEmeConsumptionFacility = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeConsumptionFacility/' + id,
    method: 'delete'
  });
};
